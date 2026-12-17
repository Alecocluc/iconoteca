package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Box32: ImageVector
    get() {
        if (_Box32 != null) {
            return _Box32!!
        }
        _Box32 = ImageVector.Builder(
            name = "Box32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.62f, 2.55f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.24f, 0f)
                lineTo(11.3f, 3.74f)
                lineToRelative(13f, 5f)
                lineTo(28.79f, 7f)
                curveToRelative(-0.26f, -0.2f, -0.55f, -0.38f, -0.87f, -0.5f)
                lineToRelative(-10.3f, -3.96f)
                close()
                moveToRelative(3.9f, 7.26f)
                lineToRelative(-13f, -5f)
                lineToRelative(-4.44f, 1.7f)
                curveToRelative(-0.32f, 0.12f, -0.6f, 0.3f, -0.87f, 0.5f)
                lineTo(16f, 11.93f)
                lineToRelative(5.51f, -2.12f)
                close()
                moveTo(2f, 9.55f)
                curveToRelative(0f, -0.29f, 0.04f, -0.56f, 0.1f, -0.82f)
                lineTo(15f, 13.69f)
                verticalLineToRelative(15.95f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.62f, -0.19f)
                lineToRelative(-10.3f, -3.96f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 22.45f)
                verticalLineTo(9.55f)
                close()
                moveToRelative(15.62f, 19.9f)
                curveToRelative(-0.2f, 0.08f, -0.41f, 0.14f, -0.62f, 0.19f)
                verticalLineTo(13.69f)
                lineToRelative(12.9f, -4.96f)
                curveToRelative(0.06f, 0.26f, 0.1f, 0.53f, 0.1f, 0.82f)
                verticalLineToRelative(12.9f)
                curveToRelative(0f, 1.35f, -0.83f, 2.56f, -2.08f, 3.04f)
                lineToRelative(-10.3f, 3.96f)
                close()
            }
        }.build()
        return _Box32!!
    }

@Suppress("ObjectPropertyName")
private var _Box32: ImageVector? = null
