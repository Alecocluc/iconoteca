package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCard28: ImageVector
    get() {
        if (_ContactCard28 != null) {
            return _ContactCard28!!
        }
        _ContactCard28 = ImageVector.Builder(
            name = "ContactCard28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 24f)
                horizontalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 26f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(15f, 11.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 3.25f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(-4.5f, -3.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveTo(7f, 14.5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.5f)
                reflectiveCurveToRelative(-0.5f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(6f, 16f, 6f, 16f)
                verticalLineToRelative(-0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ContactCard28!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard28: ImageVector? = null
