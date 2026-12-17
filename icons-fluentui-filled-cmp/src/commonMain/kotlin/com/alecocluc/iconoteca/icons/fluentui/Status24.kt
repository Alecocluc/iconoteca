package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Status24: ImageVector
    get() {
        if (_Status24 != null) {
            return _Status24!!
        }
        _Status24 = ImageVector.Builder(
            name = "Status24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.03f, 3.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.94f, 4.94f)
                lineToRelative(-6.05f, 6.06f)
                curveToRelative(-0.35f, 0.35f, -0.78f, 0.6f, -1.26f, 0.72f)
                lineToRelative(-4.72f, 1.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.92f)
                lineToRelative(1.23f, -4.72f)
                curveToRelative(0.12f, -0.48f, 0.37f, -0.9f, 0.72f, -1.26f)
                lineToRelative(6.06f, -6.05f)
                close()
                moveToRelative(-1.7f, 0.27f)
                arcTo(9.01f, 9.01f, 0f, true, false, 12f, 21f)
                arcToRelative(9f, 9f, 0f, false, false, 8.7f, -11.33f)
                lineToRelative(-1.27f, 1.27f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -6.36f, -6.36f)
                lineToRelative(1.26f, -1.28f)
                close()
            }
        }.build()
        return _Status24!!
    }

@Suppress("ObjectPropertyName")
private var _Status24: ImageVector? = null
