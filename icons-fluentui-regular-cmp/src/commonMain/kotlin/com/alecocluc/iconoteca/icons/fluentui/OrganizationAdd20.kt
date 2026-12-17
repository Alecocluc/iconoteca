package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OrganizationAdd20: ImageVector
    get() {
        if (_OrganizationAdd20 != null) {
            return _OrganizationAdd20!!
        }
        _OrganizationAdd20 = ImageVector.Builder(
            name = "OrganizationAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 0.5f, 5.96f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(1.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.47f, 1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.04f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 0f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(7.96f)
                arcTo(3f, 3f, 0f, false, true, 10f, 2f)
                close()
                moveTo(5.5f, 13f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(9f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(10f, 3f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _OrganizationAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _OrganizationAdd20: ImageVector? = null
