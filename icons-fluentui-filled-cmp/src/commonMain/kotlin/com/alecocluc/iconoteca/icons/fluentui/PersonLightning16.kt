package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonLightning16: ImageVector
    get() {
        if (_PersonLightning16 != null) {
            return _PersonLightning16!!
        }
        _PersonLightning16 = ImageVector.Builder(
            name = "PersonLightning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.12f, 11.92f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.9f, 2f)
                curveToRelative(-0.32f, 0.05f, -0.66f, 0.08f, -1.02f, 0.08f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(5.25f)
                lineToRelative(-1.63f, 3.92f)
                close()
                moveTo(7f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveTo(8.5f, 13f)
                horizontalLineToRelative(1.75f)
                lineToRelative(-0.59f, 2.36f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(0.78f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-3.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                close()
            }
        }.build()
        return _PersonLightning16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLightning16: ImageVector? = null
