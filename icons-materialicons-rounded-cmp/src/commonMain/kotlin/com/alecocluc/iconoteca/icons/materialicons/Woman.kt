package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Woman: ImageVector
    get() {
        if (_Woman != null) {
            return _Woman!!
        }
        _Woman = ImageVector.Builder(
            name = "Woman",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.45f, 14.63f)
                lineToRelative(-2.52f, -6.32f)
                curveToRelative(-0.32f, -0.79f, -1.08f, -1.3f, -1.94f, -1.31f)
                curveToRelative(-0.85f, 0f, -1.62f, 0.51f, -1.94f, 1.31f)
                lineToRelative(-2.52f, 6.32f)
                curveToRelative(-0.25f, 0.66f, 0.24f, 1.37f, 0.94f, 1.37f)
                horizontalLineTo(10f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1.53f)
                curveToRelative(0.7f, 0f, 1.19f, -0.71f, 0.92f, -1.37f)
                close()
            }
        }.build()
        return _Woman!!
    }

@Suppress("ObjectPropertyName")
private var _Woman: ImageVector? = null
