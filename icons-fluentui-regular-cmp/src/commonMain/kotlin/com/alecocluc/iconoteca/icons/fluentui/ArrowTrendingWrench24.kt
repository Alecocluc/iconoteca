package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrendingWrench24: ImageVector
    get() {
        if (_ArrowTrendingWrench24 != null) {
            return _ArrowTrendingWrench24!!
        }
        _ArrowTrendingWrench24 = ImageVector.Builder(
            name = "ArrowTrendingWrench24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.19f)
                lineTo(13f, 9.94f)
                lineToRelative(-2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-6.5f, 6.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(5.97f, -5.97f)
                lineToRelative(2.22f, 2.22f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.97f, -5.97f)
                verticalLineToRelative(3.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-0.52f, 8.08f)
                curveToRelative(0.25f, -0.25f, 0.17f, -0.67f, -0.18f, -0.75f)
                arcToRelative(4f, 4f, 0f, false, false, -4.54f, 5.47f)
                lineToRelative(-3.74f, 3.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(3.74f, -3.74f)
                arcToRelative(4f, 4f, 0f, false, false, 5.47f, -4.54f)
                curveToRelative(-0.08f, -0.35f, -0.5f, -0.44f, -0.75f, -0.19f)
                lineToRelative(-1.74f, 1.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(1.74f, -1.75f)
                close()
            }
        }.build()
        return _ArrowTrendingWrench24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingWrench24: ImageVector? = null
