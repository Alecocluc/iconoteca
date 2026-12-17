package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AddToDrive: ImageVector
    get() {
        if (_AddToDrive != null) {
            return _AddToDrive!!
        }
        _AddToDrive = ImageVector.Builder(
            name = "AddToDrive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 21f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-4.97f, 0.5f)
                horizontalLineTo(5.66f)
                curveToRelative(-0.72f, 0f, -1.38f, -0.38f, -1.73f, -1f)
                lineToRelative(-2.36f, -4.1f)
                curveToRelative(-0.36f, -0.62f, -0.35f, -1.38f, 0.01f, -2f)
                lineTo(7.92f, 3.49f)
                curveToRelative(0.36f, -0.61f, 1.02f, -0.99f, 1.73f, -0.99f)
                horizontalLineToRelative(4.7f)
                curveToRelative(0.71f, 0f, 1.37f, 0.38f, 1.73f, 0.99f)
                lineToRelative(4.48f, 7.71f)
                arcToRelative(6.176f, 6.176f, 0f, false, false, -2.4f, -0.14f)
                lineTo(14.35f, 4.5f)
                horizontalLineToRelative(-4.7f)
                lineTo(3.31f, 15.41f)
                lineToRelative(2.35f, 4.09f)
                horizontalLineToRelative(7.89f)
                curveToRelative(0.35f, 0.77f, 0.85f, 1.45f, 1.48f, 2f)
                close()
                moveTo(13.34f, 15f)
                curveToRelative(-0.22f, 0.63f, -0.34f, 1.3f, -0.34f, 2f)
                horizontalLineTo(7.25f)
                lineToRelative(-0.73f, -1.27f)
                lineToRelative(4.58f, -7.98f)
                horizontalLineToRelative(1.8f)
                lineToRelative(2.53f, 4.42f)
                curveToRelative(-0.56f, 0.42f, -1.05f, 0.93f, -1.44f, 1.51f)
                lineToRelative(-2f, -3.49f)
                lineTo(9.25f, 15f)
                horizontalLineToRelative(4.09f)
                close()
            }
        }.build()
        return _AddToDrive!!
    }

@Suppress("ObjectPropertyName")
private var _AddToDrive: ImageVector? = null
