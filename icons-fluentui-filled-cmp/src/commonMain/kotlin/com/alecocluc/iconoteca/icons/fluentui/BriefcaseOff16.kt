package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BriefcaseOff16: ImageVector
    get() {
        if (_BriefcaseOff16 != null) {
            return _BriefcaseOff16!!
        }
        _BriefcaseOff16 = ImageVector.Builder(
            name = "BriefcaseOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                lineToRelative(0.07f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.07f, -0.07f)
                lineToRelative(-0.96f, -0.95f)
                curveToRelative(-0.22f, 0.06f, -0.45f, 0.1f, -0.69f, 0.1f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 11.5f)
                verticalLineTo(8.95f)
                arcTo(3.49f, 3.49f, 0f, false, false, 3.5f, 10f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(0.3f)
                lineTo(7.32f, 8.03f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 8.5f)
                verticalLineTo(9f)
                horizontalLineTo(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.2f, -4.99f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(15f, 11.5f)
                curveToRelative(0f, 0.4f, -0.1f, 0.78f, -0.26f, 1.11f)
                lineTo(12.12f, 10f)
                horizontalLineToRelative(0.38f)
                curveToRelative(0.98f, 0f, 1.86f, -0.4f, 2.5f, -1.05f)
                verticalLineToRelative(2.55f)
                close()
                moveTo(9.25f, 1f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-1.38f)
                lineToRelative(-5f, -5f)
                horizontalLineTo(10f)
                verticalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.25f, 2f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.13f)
                lineToRelative(-1f, -1f)
                verticalLineToRelative(-0.13f)
                curveTo(5f, 1.78f, 5.78f, 1f, 6.75f, 1f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _BriefcaseOff16!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseOff16: ImageVector? = null
