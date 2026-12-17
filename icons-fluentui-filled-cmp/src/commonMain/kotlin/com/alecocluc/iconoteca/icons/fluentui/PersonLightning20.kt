package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonLightning20: ImageVector
    get() {
        if (_PersonLightning20 != null) {
            return _PersonLightning20!!
        }
        _PersonLightning20 = ImageVector.Builder(
            name = "PersonLightning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 10f, 18f)
                curveToRelative(0.6f, 0f, 1.19f, -0.04f, 1.75f, -0.12f)
                lineToRelative(0.22f, -0.88f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.38f, -2.08f)
                lineTo(11.75f, 11f)
                horizontalLineTo(5.01f)
                close()
                moveToRelative(7.61f, 5f)
                curveToRelative(0.33f, 0f, 0.57f, 0.3f, 0.49f, 0.62f)
                lineToRelative(-0.44f, 1.74f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.66f)
                lineToRelative(0.56f, -1.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-3.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                horizontalLineToRelative(1.11f)
                close()
            }
        }.build()
        return _PersonLightning20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLightning20: ImageVector? = null
