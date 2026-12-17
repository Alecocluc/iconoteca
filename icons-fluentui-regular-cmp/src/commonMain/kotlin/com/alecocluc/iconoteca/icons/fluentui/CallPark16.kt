package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CallPark16: ImageVector
    get() {
        if (_CallPark16 != null) {
            return _CallPark16!!
        }
        _CallPark16 = ImageVector.Builder(
            name = "CallPark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(12f, 5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
                moveTo(6.57f, 3f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.2f, -0.88f)
                lineToRelative(-0.26f, 0.1f)
                arcToRelative(3.1f, 3.1f, 0f, false, false, -2.07f, 3.34f)
                curveToRelative(0.2f, 1.32f, 0.65f, 3.07f, 1.59f, 4.55f)
                arcToRelative(14.36f, 14.36f, 0f, false, false, 2.92f, 3.2f)
                curveToRelative(1.25f, 1.05f, 3f, 0.82f, 4.13f, -0.24f)
                lineToRelative(0.3f, -0.28f)
                curveToRelative(0.7f, -0.66f, 0.73f, -1.78f, 0.06f, -2.48f)
                lineToRelative(-0.81f, -0.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.35f, -0.44f)
                lineToRelative(-1.51f, 0.27f)
                arcTo(4.16f, 4.16f, 0f, false, true, 6.02f, 7f)
                lineToRelative(0.94f, -1.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.2f, -1.6f)
                lineToRelative(-0.59f, -1.22f)
                close()
                moveToRelative(0.38f, 7.24f)
                curveToRelative(0.1f, 0.08f, 0.24f, 0.11f, 0.38f, 0.09f)
                lineTo(9.06f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, 0.15f)
                lineToRelative(0.8f, 0.84f)
                curveToRelative(0.3f, 0.3f, 0.28f, 0.78f, -0.02f, 1.07f)
                lineToRelative(-0.3f, 0.27f)
                curveToRelative(-0.82f, 0.78f, -2f, 0.88f, -2.8f, 0.21f)
                curveToRelative(-0.9f, -0.75f, -1.95f, -1.77f, -2.72f, -2.98f)
                arcTo(11.19f, 11.19f, 0f, false, true, 3.03f, 5.4f)
                curveToRelative(-0.15f, -0.96f, 0.45f, -1.88f, 1.43f, -2.25f)
                lineToRelative(0.27f, -0.1f)
                curveToRelative(0.36f, -0.13f, 0.77f, 0.03f, 0.94f, 0.39f)
                lineToRelative(0.58f, 1.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, 0.53f)
                lineTo(5.1f, 6.53f)
                curveToRelative(-0.08f, 0.1f, -0.1f, 0.36f, -0.1f, 0.36f)
                verticalLineToRelative(0.02f)
                arcToRelative(2.22f, 2.22f, 0f, false, false, 0.02f, 0.16f)
                arcToRelative(5f, 5f, 0f, false, false, 1.91f, 3.17f)
                horizontalLineToRelative(0.01f)
                close()
            }
        }.build()
        return _CallPark16!!
    }

@Suppress("ObjectPropertyName")
private var _CallPark16: ImageVector? = null
