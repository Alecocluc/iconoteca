package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Accessibility24: ImageVector
    get() {
        if (_Accessibility24 != null) {
            return _Accessibility24!!
        }
        _Accessibility24 = ImageVector.Builder(
            name = "Accessibility24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                arcTo(2.25f, 2.25f, 0f, true, false, 12f, 2f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveTo(6.15f, 4.18f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -2.96f, 1.18f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, 1.18f, 2.96f)
                lineTo(7.39f, 9.6f)
                arcToRelative(1f, 1f, 0f, false, true, 0.61f, 0.92f)
                verticalLineToRelative(3.04f)
                lineToRelative(-1.88f, 5.46f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.26f, 1.46f)
                lineToRelative(1.38f, -4.02f)
                curveToRelative(0.08f, -0.23f, 0.4f, -0.23f, 0.48f, 0f)
                lineToRelative(1.38f, 4.02f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.26f, -1.46f)
                lineTo(16f, 13.56f)
                verticalLineToRelative(-3.04f)
                arcToRelative(1f, 1f, 0f, false, true, 0.61f, -0.92f)
                lineToRelative(3.02f, -1.28f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, 1.18f, -2.96f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -2.96f, -1.18f)
                lineToRelative(-1.6f, 0.68f)
                curveToRelative(-0.35f, 0.14f, -0.58f, 0.42f, -0.7f, 0.73f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -7.1f, 0f)
                curveToRelative(-0.12f, -0.3f, -0.35f, -0.59f, -0.7f, -0.73f)
                lineToRelative(-1.6f, -0.68f)
                close()
            }
        }.build()
        return _Accessibility24!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility24: ImageVector? = null
