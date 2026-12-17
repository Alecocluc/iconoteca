package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonStar16: ImageVector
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
                moveTo(2f, 10f)
                curveToRelative(0f, 1.8f, 1.55f, 3.65f, 4.22f, 3.96f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.72f, -1.16f)
                curveTo(3.88f, 12.33f, 3f, 11.13f, 3f, 10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.67f, 2f, 9.5f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(7.75f, -5.75f)
                curveToRelative(0f, 0.29f, -0.04f, 0.56f, -0.12f, 0.82f)
                curveToRelative(-0.49f, 0.08f, -0.95f, 0.22f, -1.39f, 0.41f)
                arcTo(1.74f, 1.74f, 0f, false, false, 7f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0.4f, 3.45f)
                curveToRelative(-0.4f, 0.28f, -0.76f, 0.6f, -1.07f, 0.97f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.42f, -2.67f)
                close()
                moveTo(15f, 10.5f)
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
