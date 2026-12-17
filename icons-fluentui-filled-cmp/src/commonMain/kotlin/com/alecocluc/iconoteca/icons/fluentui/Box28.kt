package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Box28: ImageVector
    get() {
        if (_Box28 != null) {
            return _Box28!!
        }
        _Box28 = ImageVector.Builder(
            name = "Box28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.4f, 2.5f)
                curveToRelative(-0.9f, -0.36f, -1.9f, -0.36f, -2.8f, 0f)
                lineTo(9.7f, 3.67f)
                lineToRelative(11.25f, 4.5f)
                lineToRelative(4.1f, -1.65f)
                curveToRelative(-0.22f, -0.2f, -0.48f, -0.35f, -0.77f, -0.47f)
                lineTo(15.4f, 2.5f)
                close()
                moveToRelative(3.52f, 6.47f)
                lineTo(7.67f, 4.47f)
                lineTo(3.73f, 6.06f)
                curveToRelative(-0.29f, 0.12f, -0.55f, 0.28f, -0.77f, 0.47f)
                lineTo(14f, 10.94f)
                lineToRelative(4.92f, -1.97f)
                close()
                moveTo(2f, 8.6f)
                curveToRelative(0f, -0.27f, 0.05f, -0.54f, 0.12f, -0.8f)
                lineToRelative(11.13f, 4.46f)
                verticalLineToRelative(13.43f)
                curveToRelative(-0.22f, -0.04f, -0.43f, -0.1f, -0.64f, -0.19f)
                lineToRelative(-8.88f, -3.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 19.4f)
                verticalLineTo(8.6f)
                close()
                moveToRelative(13.4f, 16.9f)
                curveToRelative(-0.21f, 0.08f, -0.43f, 0.15f, -0.65f, 0.2f)
                verticalLineTo(12.25f)
                lineTo(25.88f, 7.8f)
                curveToRelative(0.08f, 0.25f, 0.12f, 0.52f, 0.12f, 0.8f)
                verticalLineTo(19.4f)
                curveToRelative(0f, 1.12f, -0.68f, 2.13f, -1.73f, 2.55f)
                lineTo(15.4f, 25.5f)
                close()
            }
        }.build()
        return _Box28!!
    }

@Suppress("ObjectPropertyName")
private var _Box28: ImageVector? = null
