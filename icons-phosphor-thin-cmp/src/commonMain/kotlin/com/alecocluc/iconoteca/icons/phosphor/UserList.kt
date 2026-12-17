package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserList: ImageVector
    get() {
        if (_UserList != null) {
            return _UserList!!
        }
        _UserList = ImageVector.Builder(
            name = "UserList",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(152f)
                arcTo(4f, 4f, 0f, false, true, 148f, 80f)
                close()
                moveToRelative(100f, 44f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(147.87f, 191f)
                arcToRelative(4f, 4f, 0f, false, true, -2.87f, 4.87f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, -1f, 0.13f)
                arcToRelative(4f, 4f, 0f, false, true, -3.87f, -3f)
                curveToRelative(-6.71f, -26.08f, -32f, -45f, -60.13f, -45f)
                reflectiveCurveToRelative(-53.41f, 18.92f, -60.13f, 45f)
                arcToRelative(4f, 4f, 0f, true, true, -7.74f, -2f)
                curveToRelative(5.92f, -23f, 24.57f, -41.14f, 47.52f, -48f)
                arcToRelative(44f, 44f, 0f, true, true, 40.7f, 0f)
                curveTo(123.3f, 149.86f, 142f, 168f, 147.87f, 191f)
                close()
                moveTo(80f, 140f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 80f, 140f)
                close()
            }
        }.build()
        return _UserList!!
    }

@Suppress("ObjectPropertyName")
private var _UserList: ImageVector? = null
