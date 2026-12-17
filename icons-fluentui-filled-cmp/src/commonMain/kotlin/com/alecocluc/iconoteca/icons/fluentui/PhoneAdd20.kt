package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneAdd20: ImageVector
    get() {
        if (_PhoneAdd20 != null) {
            return _PhoneAdd20!!
        }
        _PhoneAdd20 = ImageVector.Builder(
            name = "PhoneAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4.76f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -1.24f, -3f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.52f)
                arcTo(5.5f, 5.5f, 0f, false, true, 14f, 9.02f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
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
                close()
            }
        }.build()
        return _PhoneAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneAdd20: ImageVector? = null
