package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckboxPerson16: ImageVector
    get() {
        if (_CheckboxPerson16 != null) {
            return _CheckboxPerson16!!
        }
        _CheckboxPerson16 = ImageVector.Builder(
            name = "CheckboxPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 3.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(4.55f)
                curveToRelative(0.07f, -0.37f, 0.23f, -0.7f, 0.45f, -1f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-7f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.54f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, 1f, 0f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(6.35f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(6f, 8.29f)
                lineTo(4.85f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(9f, 14.75f, 9f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _CheckboxPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckboxPerson16: ImageVector? = null
