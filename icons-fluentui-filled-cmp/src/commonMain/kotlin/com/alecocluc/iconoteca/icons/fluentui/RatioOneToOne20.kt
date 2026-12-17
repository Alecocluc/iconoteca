package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RatioOneToOne20: ImageVector
    get() {
        if (_RatioOneToOne20 != null) {
            return _RatioOneToOne20!!
        }
        _RatioOneToOne20 = ImageVector.Builder(
            name = "RatioOneToOne20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 13.25f)
                verticalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(7f, 7.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8.3f)
                lineToRelative(-0.28f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.44f, -0.9f)
                lineToRelative(1f, -0.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 7.5f)
                close()
                moveToRelative(7f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8.3f)
                lineToRelative(-0.28f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.44f, -0.9f)
                lineToRelative(1f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.72f, 0.45f)
                close()
                moveToRelative(-4f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(9.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _RatioOneToOne20!!
    }

@Suppress("ObjectPropertyName")
private var _RatioOneToOne20: ImageVector? = null
