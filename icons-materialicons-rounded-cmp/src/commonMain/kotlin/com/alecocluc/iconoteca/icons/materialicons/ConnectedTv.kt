package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ConnectedTv: ImageVector
    get() {
        if (_ConnectedTv != null) {
            return _ConnectedTv!!
        }
        _ConnectedTv = ImageVector.Builder(
            name = "ConnectedTv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 3f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(22f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
                moveTo(7f, 15.97f)
                arcTo(2.007f, 2.007f, 0f, false, false, 5.03f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.03f)
                close()
                moveToRelative(-1.38f, -3.42f)
                curveToRelative(1.44f, 0.26f, 2.58f, 1.4f, 2.83f, 2.84f)
                curveToRelative(0.06f, 0.36f, 0.37f, 0.61f, 0.73f, 0.61f)
                curveToRelative(0.46f, 0f, 0.82f, -0.41f, 0.75f, -0.86f)
                arcToRelative(4.998f, 4.998f, 0f, false, false, -4.06f, -4.06f)
                arcToRelative(0.746f, 0.746f, 0f, false, false, -0.87f, 0.74f)
                curveToRelative(0f, 0.37f, 0.26f, 0.67f, 0.62f, 0.73f)
                close()
                moveToRelative(0.02f, -3.02f)
                curveToRelative(3.07f, 0.3f, 5.52f, 2.75f, 5.83f, 5.82f)
                curveToRelative(0.04f, 0.37f, 0.37f, 0.65f, 0.74f, 0.65f)
                curveToRelative(0.45f, 0f, 0.79f, -0.4f, 0.75f, -0.85f)
                arcToRelative(8.001f, 8.001f, 0f, false, false, -7.11f, -7.1f)
                arcToRelative(0.756f, 0.756f, 0f, false, false, -0.85f, 0.74f)
                curveToRelative(0f, 0.37f, 0.27f, 0.71f, 0.64f, 0.74f)
                close()
            }
        }.build()
        return _ConnectedTv!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectedTv: ImageVector? = null
