package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Accessibility16: ImageVector
    get() {
        if (_Accessibility16 != null) {
            return _Accessibility16!!
        }
        _Accessibility16 = ImageVector.Builder(
            name = "Accessibility16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.5f)
                arcTo(1.75f, 1.75f, 0f, true, false, 8f, 1f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
                moveTo(4.2f, 3.12f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -2.08f, 0.87f)
                curveToRelative(-0.33f, 0.81f, 0.06f, 1.74f, 0.87f, 2.07f)
                lineToRelative(1.7f, 0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.31f, 0.47f)
                verticalLineToRelative(1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, 0.23f)
                lineToRelative(-1.75f, 3.3f)
                arcToRelative(1.6f, 1.6f, 0f, true, false, 2.8f, 1.5f)
                lineToRelative(1.79f, -3.35f)
                curveToRelative(0.1f, -0.18f, 0.35f, -0.18f, 0.44f, 0f)
                lineTo(10f, 14.16f)
                arcToRelative(1.6f, 1.6f, 0f, true, false, 2.81f, -1.5f)
                lineToRelative(-1.75f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.23f)
                verticalLineTo(7.2f)
                curveToRelative(0f, -0.2f, 0.12f, -0.4f, 0.31f, -0.47f)
                lineToRelative(1.7f, -0.68f)
                curveToRelative(0.81f, -0.33f, 1.2f, -1.26f, 0.87f, -2.07f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -2.08f, -0.87f)
                lineToRelative(-0.78f, 0.31f)
                curveToRelative(-0.26f, 0.1f, -0.44f, 0.3f, -0.54f, 0.52f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.96f, 0f)
                curveToRelative(-0.1f, -0.22f, -0.28f, -0.42f, -0.54f, -0.52f)
                lineToRelative(-0.78f, -0.31f)
                close()
            }
        }.build()
        return _Accessibility16!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility16: ImageVector? = null
