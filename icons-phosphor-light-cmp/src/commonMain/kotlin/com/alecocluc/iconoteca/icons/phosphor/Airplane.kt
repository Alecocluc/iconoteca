package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Airplane: ImageVector
    get() {
        if (_Airplane != null) {
            return _Airplane!!
        }
        _Airplane = ImageVector.Builder(
            name = "Airplane",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.68f, 130.63f)
                lineTo(158f, 92.29f)
                verticalLineTo(48f)
                arcToRelative(30f, 30f, 0f, false, false, -60f, 0f)
                verticalLineTo(92.29f)
                lineTo(21.32f, 130.63f)
                arcTo(6f, 6f, 0f, false, false, 18f, 136f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 7.18f, 5.88f)
                lineTo(98f, 159.32f)
                verticalLineToRelative(22.19f)
                lineTo(83.76f, 195.76f)
                arcTo(6f, 6f, 0f, false, false, 82f, 200f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.23f, 5.57f)
                lineTo(128f, 222.46f)
                lineToRelative(37.77f, 15.11f)
                arcTo(6f, 6f, 0f, false, false, 174f, 232f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, -1.76f, -4.24f)
                lineTo(158f, 181.51f)
                verticalLineTo(159.32f)
                lineToRelative(72.82f, 14.56f)
                arcTo(6f, 6f, 0f, false, false, 238f, 168f)
                verticalLineTo(136f)
                arcTo(6f, 6f, 0f, false, false, 234.68f, 130.63f)
                close()
                moveTo(226f, 160.68f)
                lineToRelative(-72.82f, -14.56f)
                arcTo(6f, 6f, 0f, false, false, 146f, 152f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 1.76f, 4.24f)
                lineTo(162f, 202.49f)
                verticalLineToRelative(20.65f)
                lineToRelative(-31.77f, -12.71f)
                arcToRelative(6f, 6f, 0f, false, false, -4.46f, 0f)
                lineTo(94f, 223.14f)
                verticalLineTo(202.49f)
                lineToRelative(14.24f, -14.25f)
                arcTo(6f, 6f, 0f, false, false, 110f, 184f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -7.18f, -5.88f)
                lineTo(30f, 160.68f)
                verticalLineToRelative(-21f)
                lineToRelative(76.68f, -38.34f)
                arcTo(6f, 6f, 0f, false, false, 110f, 96f)
                verticalLineTo(48f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 3.32f, 5.37f)
                lineTo(226f, 139.71f)
                close()
            }
        }.build()
        return _Airplane!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane: ImageVector? = null
