package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Status24: ImageVector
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
                moveTo(17.09f, 4.09f)
                arcTo(2f, 2f, 0f, true, true, 19.9f, 6.9f)
                lineToRelative(-6.06f, 6.06f)
                curveToRelative(-0.15f, 0.16f, -0.35f, 0.27f, -0.57f, 0.33f)
                lineToRelative(-3.48f, 0.9f)
                lineToRelative(0.9f, -3.48f)
                curveToRelative(0.06f, -0.22f, 0.17f, -0.42f, 0.33f, -0.57f)
                lineToRelative(6.06f, -6.06f)
                close()
                moveToRelative(3.88f, -1.06f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.94f, 0f)
                lineTo(9.97f, 9.08f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.72f, 1.26f)
                lineToRelative(-1.23f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(4.72f, -1.23f)
                curveToRelative(0.48f, -0.12f, 0.9f, -0.37f, 1.26f, -0.72f)
                lineToRelative(6.05f, -6.06f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -4.94f)
                close()
                moveTo(12f, 3f)
                curveToRelative(0.8f, 0f, 1.59f, 0.1f, 2.33f, 0.3f)
                lineToRelative(-1.27f, 1.27f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 6.36f, 6.36f)
                lineToRelative(1.28f, -1.26f)
                arcTo(9.01f, 9.01f, 0f, true, true, 12f, 3f)
                close()
            }
        }.build()
        return _Status24!!
    }

@Suppress("ObjectPropertyName")
private var _Status24: ImageVector? = null
