package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduationAdd20: ImageVector
    get() {
        if (_HatGraduationAdd20 != null) {
            return _HatGraduationAdd20!!
        }
        _HatGraduationAdd20 = ImageVector.Builder(
            name = "HatGraduationAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(-3.5f, 9.1f)
                lineToRelative(2.79f, -1.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -4.7f, -7.97f)
                arcToRelative(3f, 3f, 0f, false, false, -1.08f, 0.37f)
                lineTo(1.26f, 7.56f)
                arcTo(0.5f, 0.5f, 0f, false, false, 1f, 8f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(8.86f)
                lineToRelative(6.5f, 3.74f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 0f)
                close()
                moveTo(4f, 14.5f)
                verticalLineToRelative(-3.34f)
                lineToRelative(4f, 2.3f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 0f)
                lineToRelative(4f, -2.3f)
                verticalLineToRelative(3.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.03f, 0.03f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, -0.38f, 0.32f)
                arcTo(9.1f, 9.1f, 0f, false, true, 10f, 17f)
                arcToRelative(9.1f, 9.1f, 0f, false, true, -5.74f, -2.05f)
                arcToRelative(3.81f, 3.81f, 0f, false, true, -0.08f, -0.07f)
                lineToRelative(-0.02f, -0.03f)
                arcTo(0.51f, 0.51f, 0f, false, true, 4f, 14.5f)
                close()
            }
        }.build()
        return _HatGraduationAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduationAdd20: ImageVector? = null
