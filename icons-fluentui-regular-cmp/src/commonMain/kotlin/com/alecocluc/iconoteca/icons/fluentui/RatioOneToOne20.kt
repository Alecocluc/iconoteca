package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RatioOneToOne20: ImageVector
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
                moveTo(6.76f, 7.07f)
                curveToRelative(0.15f, 0.1f, 0.24f, 0.26f, 0.24f, 0.43f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8.3f)
                lineToRelative(-0.28f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.44f, -0.9f)
                lineToRelative(1f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.02f)
                close()
                moveTo(14f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, -0.45f)
                lineToRelative(-1f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.44f, 0.9f)
                lineTo(13f, 8.3f)
                verticalLineToRelative(4.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-4f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(9.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 16f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(4.75f, 5f)
                curveTo(3.78f, 5f, 3f, 5.78f, 3f, 6.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveTo(17f, 5.78f, 16.22f, 5f, 15.25f, 5f)
                horizontalLineTo(4.75f)
                close()
            }
        }.build()
        return _RatioOneToOne20!!
    }

@Suppress("ObjectPropertyName")
private var _RatioOneToOne20: ImageVector? = null
