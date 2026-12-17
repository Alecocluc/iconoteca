package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cut28: ImageVector
    get() {
        if (_Cut28 != null) {
            return _Cut28!!
        }
        _Cut28 = ImageVector.Builder(
            name = "Cut28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.33f, 2.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 0.14f)
                lineToRelative(0.04f, 0.06f)
                lineToRelative(9.5f, 14.15f)
                arcTo(4.98f, 4.98f, 0f, false, true, 25f, 21f)
                arcToRelative(5f, 5f, 0f, true, true, -8.38f, -3.69f)
                lineTo(14f, 13.41f)
                lineToRelative(-2.62f, 3.9f)
                arcTo(4.99f, 4.99f, 0f, false, true, 8f, 26f)
                arcToRelative(5f, 5f, 0f, true, true, 2.13f, -9.52f)
                lineToRelative(2.97f, -4.42f)
                lineToRelative(-5.97f, -8.9f)
                lineToRelative(-0.04f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.24f, -0.97f)
                close()
                moveTo(8f, 17.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 2.12f, 0.72f)
                lineToRelative(-0.17f, -0.13f)
                arcTo(3.48f, 3.48f, 0f, false, false, 8f, 17.5f)
                close()
                moveToRelative(12f, 0f)
                curveToRelative(-0.72f, 0f, -1.4f, 0.22f, -1.95f, 0.6f)
                lineToRelative(-0.17f, 0.12f)
                arcTo(3.5f, 3.5f, 0f, true, false, 20f, 17.5f)
                close()
                moveToRelative(-0.33f, -15.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.24f, 0.83f)
                lineToRelative(-0.04f, 0.07f)
                lineToRelative(-5.37f, 8f)
                lineToRelative(-0.9f, -1.35f)
                lineToRelative(5.03f, -7.49f)
                lineToRelative(0.04f, -0.06f)
                close()
            }
        }.build()
        return _Cut28!!
    }

@Suppress("ObjectPropertyName")
private var _Cut28: ImageVector? = null
