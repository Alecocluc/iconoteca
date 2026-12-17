package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.OfficeChair: ImageVector
    get() {
        if (_OfficeChair != null) {
            return _OfficeChair!!
        }
        _OfficeChair = ImageVector.Builder(
            name = "OfficeChair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(221.61f)
                arcTo(46.07f, 46.07f, 0f, false, true, 176f, 174f)
                horizontalLineTo(134f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(26f)
                arcToRelative(30f, 30f, 0f, false, true, 30f, 30f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(18f, 18f, 0f, false, false, -18f, -18f)
                horizontalLineTo(134f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(214f)
                horizontalLineTo(96f)
                arcToRelative(18f, 18f, 0f, false, false, -18f, 18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(30f, 30f, 0f, false, true, 30f, -30f)
                horizontalLineToRelative(26f)
                verticalLineTo(174f)
                horizontalLineTo(80f)
                arcToRelative(46.07f, 46.07f, 0f, false, true, -45.61f, -40f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                arcToRelative(34f, 34f, 0f, false, false, 34f, 34f)
                horizontalLineToRelative(96f)
                arcToRelative(34f, 34f, 0f, false, false, 34f, -34f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(24f)
                arcTo(6f, 6f, 0f, false, true, 246f, 128f)
                close()
                moveTo(69.43f, 137.17f)
                arcTo(14f, 14f, 0f, false, true, 66.14f, 126f)
                lineTo(79.86f, 30f)
                arcTo(14.07f, 14.07f, 0f, false, true, 93.72f, 18f)
                horizontalLineToRelative(68.56f)
                arcToRelative(14.07f, 14.07f, 0f, false, true, 13.86f, 12f)
                lineToRelative(13.72f, 96f)
                arcTo(14f, 14f, 0f, false, true, 176f, 142f)
                horizontalLineTo(80f)
                arcTo(14f, 14f, 0f, false, true, 69.43f, 137.17f)
                close()
                moveToRelative(9.06f, -7.86f)
                arcTo(2f, 2f, 0f, false, false, 80f, 130f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, false, 1.51f, -0.69f)
                arcToRelative(2f, 2f, 0f, false, false, 0.47f, -1.59f)
                lineToRelative(-13.72f, -96f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -1.72f)
                horizontalLineTo(93.72f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 1.72f)
                lineTo(78f, 127.72f)
                arcTo(2f, 2f, 0f, false, false, 78.49f, 129.31f)
                close()
            }
        }.build()
        return _OfficeChair!!
    }

@Suppress("ObjectPropertyName")
private var _OfficeChair: ImageVector? = null
