package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrendingLines24: ImageVector
    get() {
        if (_ArrowTrendingLines24 != null) {
            return _ArrowTrendingLines24!!
        }
        _ArrowTrendingLines24 = ImageVector.Builder(
            name = "ArrowTrendingLines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.75f, 2f)
                horizontalLineToRelative(4.55f)
                lineToRelative(0.1f, 0.01f)
                lineToRelative(0.1f, 0.03f)
                lineToRelative(0.06f, 0.03f)
                curveToRelative(0.08f, 0.03f, 0.16f, 0.08f, 0.22f, 0.15f)
                lineToRelative(0.04f, 0.04f)
                lineToRelative(0.04f, 0.06f)
                lineToRelative(0.06f, 0.09f)
                lineToRelative(0.04f, 0.09f)
                lineToRelative(0.02f, 0.06f)
                lineToRelative(0.01f, 0.07f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(4.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(4.56f)
                lineTo(14.06f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineTo(13f, 11f)
                lineTo(9.97f, 8.09f)
                lineToRelative(-5.69f, 5.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineTo(9.44f, 6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(3.03f, 2.9f)
                lineToRelative(5.9f, -5.9f)
                horizontalLineToRelative(-2.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                close()
                moveToRelative(-13f, 15f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(5.75f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(13.75f, 15f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(5.75f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _ArrowTrendingLines24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingLines24: ImageVector? = null
