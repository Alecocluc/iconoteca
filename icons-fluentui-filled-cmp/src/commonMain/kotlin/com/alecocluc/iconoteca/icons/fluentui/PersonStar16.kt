package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonStar16: ImageVector
    get() {
        if (_PersonStar16 != null) {
            return _PersonStar16!!
        }
        _PersonStar16 = ImageVector.Builder(
            name = "PersonStar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.33f, 6.92f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 3.3f, -1.85f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -3.3f, 1.85f)
                close()
                moveTo(5f, 10.5f)
                curveToRelative(0f, -0.9f, 0.22f, -1.75f, 0.6f, -2.5f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.8f, 1.55f, 3.65f, 4.22f, 3.96f)
                arcTo(5.48f, 5.48f, 0f, false, true, 5f, 10.5f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.02f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, 0f)
                lineTo(9.55f, 9.4f)
                horizontalLineTo(8f)
                curveToRelative(-0.48f, 0f, -0.68f, 0.65f, -0.3f, 0.95f)
                lineToRelative(1.26f, 0.94f)
                lineToRelative(-0.48f, 1.53f)
                curveToRelative(-0.15f, 0.49f, 0.38f, 0.89f, 0.77f, 0.59f)
                lineToRelative(1.25f, -0.95f)
                lineToRelative(1.25f, 0.95f)
                curveToRelative(0.4f, 0.3f, 0.92f, -0.1f, 0.77f, -0.59f)
                lineToRelative(-0.48f, -1.53f)
                lineToRelative(1.25f, -0.94f)
                curveToRelative(0.4f, -0.3f, 0.2f, -0.95f, -0.3f, -0.95f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-0.47f, -1.53f)
                close()
            }
        }.build()
        return _PersonStar16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStar16: ImageVector? = null
