package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openaccess: ImageVector
    get() {
        if (_Openaccess != null) {
            return _Openaccess!!
        }
        _Openaccess = ImageVector.Builder(
            name = "Openaccess",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.971f, 13.486f)
                arcToRelative(7.56f, 7.56f, 0f, false, false, -0.54f, -1.043f)
                verticalLineTo(6.415f)
                arcToRelative(6.375f, 6.375f, 0f, false, false, -1.88f, -4.535f)
                arcTo(6.374f, 6.374f, 0f, false, false, 12.017f, 0f)
                horizontalLineToRelative(-0.002f)
                arcToRelative(6.374f, 6.374f, 0f, false, false, -4.536f, 1.878f)
                arcToRelative(6.375f, 6.375f, 0f, false, false, -1.88f, 4.537f)
                verticalLineToRelative(0.877f)
                horizontalLineToRelative(2.57f)
                verticalLineToRelative(-0.877f)
                curveToRelative(0f, -1.026f, 0.4f, -1.992f, 1.127f, -2.72f)
                arcToRelative(3.822f, 3.822f, 0f, false, true, 2.72f, -1.125f)
                arcToRelative(3.852f, 3.852f, 0f, false, true, 3.847f, 3.845f)
                verticalLineToRelative(3.508f)
                arcTo(7.52f, 7.52f, 0f, false, false, 12f, 8.865f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, -5.35f, 2.216f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, -2.216f, 5.35f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, 2.215f, 5.35f)
                arcTo(7.54f, 7.54f, 0f, false, false, 12f, 24f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, 5.35f, -2.216f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, 2.216f, -5.35f)
                curveToRelative(0f, -1.021f, -0.2f, -2.012f, -0.595f, -2.946f)
                close()
                moveTo(12f, 21.428f)
                arcToRelative(5.003f, 5.003f, 0f, false, true, -4.997f, -4.996f)
                arcTo(5.003f, 5.003f, 0f, false, true, 12f, 11.435f)
                arcToRelative(5.002f, 5.002f, 0f, false, true, 4.997f, 4.997f)
                arcTo(5.002f, 5.002f, 0f, false, true, 12f, 21.428f)
                close()
                moveToRelative(2.145f, -4.973f)
                arcToRelative(2.12f, 2.12f, 0f, true, true, -4.24f, 0f)
                arcToRelative(2.12f, 2.12f, 0f, false, true, 4.24f, 0f)
                close()
            }
        }.build()
        return _Openaccess!!
    }

@Suppress("ObjectPropertyName")
private var _Openaccess: ImageVector? = null
