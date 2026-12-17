package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Woman2: ImageVector
    get() {
        if (_Woman2 != null) {
            return _Woman2!!
        }
        _Woman2 = ImageVector.Builder(
            name = "Woman2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.94f, 8.31f)
                arcToRelative(2.078f, 2.078f, 0f, false, false, -2.48f, -1.24f)
                curveToRelative(-0.66f, 0.17f, -1.18f, 0.7f, -1.43f, 1.34f)
                lineToRelative(-2.48f, 6.22f)
                curveToRelative(-0.27f, 0.66f, 0.22f, 1.37f, 0.92f, 1.37f)
                horizontalLineToRelative(2.03f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2.03f)
                curveToRelative(0.71f, 0f, 1.19f, -0.71f, 0.93f, -1.37f)
                lineToRelative(-2.52f, -6.32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _Woman2!!
    }

@Suppress("ObjectPropertyName")
private var _Woman2: ImageVector? = null
