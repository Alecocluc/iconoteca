package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalligraphyPenError20: ImageVector
    get() {
        if (_CalligraphyPenError20 != null) {
            return _CalligraphyPenError20!!
        }
        _CalligraphyPenError20 = ImageVector.Builder(
            name = "CalligraphyPenError20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(14.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 5.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, -1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, 1.25f)
                close()
                moveToRelative(0f, 2.87f)
                lineToRelative(0.35f, -0.01f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.2f, 0.42f)
                lineToRelative(-3.47f, 5.91f)
                curveToRelative(-0.15f, 0.27f, -0.4f, 0.48f, -0.68f, 0.59f)
                verticalLineToRelative(-7.04f)
                arcToRelative(1f, 1f, 0f, false, false, 0.46f, -1.16f)
                curveToRelative(0.95f, 0.8f, 2.19f, 1.29f, 3.54f, 1.29f)
                close()
                moveTo(9f, 5.5f)
                curveToRelative(0f, 1.35f, 0.49f, 2.59f, 1.3f, 3.54f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 1.83f)
                verticalLineToRelative(7.04f)
                arcToRelative(1.37f, 1.37f, 0f, false, true, -0.68f, -0.59f)
                lineToRelative(-3.47f, -5.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.1f, -2.34f)
                lineToRelative(1.23f, -2.6f)
                arcTo(1.75f, 1.75f, 0f, false, true, 5f, 4.75f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(2.27f)
                lineTo(9f, 5.5f)
                close()
            }
        }.build()
        return _CalligraphyPenError20!!
    }

@Suppress("ObjectPropertyName")
private var _CalligraphyPenError20: ImageVector? = null
