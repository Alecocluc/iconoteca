package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ipfs: ImageVector
    get() {
        if (_Ipfs != null) {
            return _Ipfs!!
        }
        _Ipfs = ImageVector.Builder(
            name = "Ipfs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.608f, 6f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineToRelative(10.392f, -6f)
                verticalLineTo(6f)
                close()
                moveToRelative(-1.073f, 1.445f)
                horizontalLineToRelative(0.001f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 2.138f, 0f)
                lineToRelative(7.534f, 4.35f)
                arcToRelative(1.794f, 1.794f, 0f, false, false, 0f, 0.403f)
                lineToRelative(-7.535f, 4.35f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -2.137f, 0f)
                lineToRelative(-7.536f, -4.35f)
                arcToRelative(1.795f, 1.795f, 0f, false, false, 0f, -0.402f)
                close()
                moveTo(21.324f, 7.4f)
                curveToRelative(0.109f, 0.08f, 0.226f, 0.147f, 0.349f, 0.201f)
                verticalLineToRelative(8.7f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -1.069f, 1.852f)
                lineToRelative(-7.535f, 4.35f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -0.349f, -0.2f)
                lineToRelative(-0.009f, -8.653f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 1.07f, -1.851f)
                close()
                moveToRelative(-18.648f, 0.048f)
                lineToRelative(7.535f, 4.35f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 1.069f, 1.852f)
                verticalLineToRelative(8.7f)
                curveToRelative(-0.124f, 0.054f, -0.24f, 0.122f, -0.349f, 0.202f)
                lineToRelative(-7.535f, -4.35f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -1.069f, -1.852f)
                verticalLineToRelative(-8.7f)
                curveToRelative(0.124f, -0.054f, 0.24f, -0.122f, 0.35f, -0.202f)
                close()
            }
        }.build()
        return _Ipfs!!
    }

@Suppress("ObjectPropertyName")
private var _Ipfs: ImageVector? = null
