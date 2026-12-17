package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BriefcaseOff20: ImageVector
    get() {
        if (_BriefcaseOff20 != null) {
            return _BriefcaseOff20!!
        }
        _BriefcaseOff20 = ImageVector.Builder(
            name = "BriefcaseOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.06f, -1.06f)
                curveToRelative(-0.34f, 0.13f, -0.7f, 0.21f, -1.09f, 0.21f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-3.36f)
                curveToRelative(0.73f, 0.83f, 1.8f, 1.36f, 3f, 1.36f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.3f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.33f, 0.47f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -0.64f, -5.93f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(18f, 14f)
                curveToRelative(0f, 0.54f, -0.15f, 1.05f, -0.4f, 1.48f)
                lineTo(14.12f, 12f)
                horizontalLineTo(15f)
                curveToRelative(1.2f, 0f, 2.27f, -0.53f, 3f, -1.36f)
                verticalLineTo(14f)
                close()
                moveTo(11.25f, 2f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineToRelative(-1.88f)
                lineTo(7f, 4.88f)
                verticalLineTo(3.75f)
                curveTo(7f, 2.78f, 7.78f, 2f, 8.75f, 2f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(-2.5f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _BriefcaseOff20!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseOff20: ImageVector? = null
