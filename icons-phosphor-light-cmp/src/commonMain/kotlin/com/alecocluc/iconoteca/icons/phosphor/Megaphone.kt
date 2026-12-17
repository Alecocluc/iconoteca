package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Megaphone: ImageVector
    get() {
        if (_Megaphone != null) {
            return _Megaphone!!
        }
        _Megaphone = ImageVector.Builder(
            name = "Megaphone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 120f)
                arcToRelative(46.05f, 46.05f, 0f, false, false, -46f, -46f)
                horizontalLineTo(152.15f)
                curveTo(149.57f, 73.86f, 98.05f, 70.44f, 49f, 29.3f)
                arcTo(14f, 14f, 0f, false, false, 26f, 40f)
                verticalLineTo(200f)
                arcToRelative(13.85f, 13.85f, 0f, false, false, 8.07f, 12.68f)
                arcTo(14.16f, 14.16f, 0f, false, false, 40f, 214f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 9f, -3.3f)
                curveToRelative(40f, -33.52f, 81.57f, -42f, 97f, -44.07f)
                verticalLineToRelative(34f)
                arcToRelative(14f, 14f, 0f, false, false, 6.23f, 11.65f)
                lineToRelative(11f, 7.33f)
                arcToRelative(14f, 14f, 0f, false, false, 21.32f, -8.17f)
                lineToRelative(12.13f, -45.71f)
                arcTo(46.07f, 46.07f, 0f, false, false, 238f, 120f)
                close()
                moveTo(41.29f, 201.52f)
                arcTo(2f, 2f, 0f, false, true, 38f, 200f)
                verticalLineTo(40f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, 1.15f, -1.8f)
                arcTo(2.08f, 2.08f, 0f, false, true, 40f, 38f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 1.26f, 0.48f)
                curveToRelative(44f, 36.92f, 89f, 45.19f, 104.71f, 47f)
                verticalLineToRelative(69f)
                curveTo(130.29f, 156.33f, 85.3f, 164.61f, 41.29f, 201.52f)
                close()
                moveToRelative(131.64f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, -3.05f, 1.18f)
                lineToRelative(-11f, -7.33f)
                arcToRelative(2f, 2f, 0f, false, true, -0.89f, -1.67f)
                verticalLineTo(166f)
                horizontalLineToRelative(26.2f)
                close()
                moveTo(192f, 154f)
                horizontalLineTo(158f)
                verticalLineTo(86f)
                horizontalLineToRelative(34f)
                arcToRelative(34f, 34f, 0f, true, true, 0f, 68f)
                close()
            }
        }.build()
        return _Megaphone!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone: ImageVector? = null
