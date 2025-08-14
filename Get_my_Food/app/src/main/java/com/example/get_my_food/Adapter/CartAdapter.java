package com.example.get_my_food.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.example.get_my_food.Domain.Foods;
import com.example.get_my_food.Helper.ChangeNumberItemsListener;
import com.example.get_my_food.Helper.ManagmentCart;
import com.example.get_my_food.R;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.viewholder> {
    ArrayList<Foods> list;
    private ManagmentCart managmentCart;
    ChangeNumberItemsListener changeNumberItemsListener;

    public CartAdapter(ArrayList<Foods> list, Context context, ChangeNumberItemsListener changeNumberItemsListener) {
        this.list = list;
        managmentCart= new ManagmentCart(context);
        this.changeNumberItemsListener = changeNumberItemsListener;
    }

    /**
     * @param parent   The ViewGroup into which the new View will be added after it is bound to
     *                 an adapter position.
     * @param viewType The view type of the new View.
     * @return
     */
    @NonNull
    @Override
    public CartAdapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflate= LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_cart,parent,false);
        return new viewholder(inflate);
    }

    /**
     * @param holder   The ViewHolder which should be updated to represent the contents of the
     *                 item at the given position in the data set.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull CartAdapter.viewholder holder, int position) {
    holder.title.setText(list.get(position).getTitle());
    holder.feeEachItem.setText("$"+list.get(position).getNumberInCart()*list.get(position).getPrice());
    holder.totalEachItem.setText(list.get(position).getNumberInCart()+" * $"+(
            list.get(position).getPrice()));
    holder.num.setText(list.get(position).getNumberInCart()+"");

    Glide.with(holder.itemView.getContext())
            .load(list.get(position).getImagePath())
            .transform(new CenterCrop(),new RoundedCorners(30))
            .into(holder.pic);

    holder.plusItem.setOnClickListener(v -> managmentCart.plusNumberItem(list, position, () -> {
        notifyDataSetChanged();
        changeNumberItemsListener.change();
    }));

    holder.minusItem.setOnClickListener(v -> managmentCart.minusNumberItem(list, position, () -> {
        notifyDataSetChanged();
        changeNumberItemsListener.change();
    }));
    }

    /**
     * @return
     */
    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
        TextView title, feeEachItem, plusItem, minusItem;
        ImageView pic;
        TextView totalEachItem, num;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            title=itemView.findViewById(R.id.titleTxt);
            pic=itemView.findViewById(R.id.pic);
            feeEachItem=itemView.findViewById(R.id.feeEachItem);
            plusItem=itemView.findViewById(R.id.plusBtn);
            minusItem=itemView.findViewById(R.id.minusBtn);
            totalEachItem=itemView.findViewById(R.id.totalEachItem);
            num=itemView.findViewById(R.id.numberItemTxt);
        }
    }
}
