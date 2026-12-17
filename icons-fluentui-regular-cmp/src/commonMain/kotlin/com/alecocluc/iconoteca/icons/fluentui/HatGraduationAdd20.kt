package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduationAdd20: ImageVector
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
                moveToRelative(0f, 10.78f)
                verticalLineToRelative(-3.3f)
                curveToRelative(0.34f, -0.03f, 0.68f, -0.1f, 1f, -0.19f)
                verticalLineToRelative(3.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.03f, 0.03f)
                arcToRelative(3.66f, 3.66f, 0f, false, true, -0.38f, 0.32f)
                arcTo(9.09f, 9.09f, 0f, false, true, 10f, 17f)
                arcToRelative(9.09f, 9.09f, 0f, false, true, -5.74f, -2.05f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -0.08f, -0.07f)
                arcToRelative(0.53f, 0.53f, 0f, false, true, -0.18f, -0.39f)
                verticalLineToRelative(-4.49f)
                lineTo(2f, 8.86f)
                verticalLineToRelative(4.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.19f, 0.1f, -0.35f, 0.26f, -0.44f)
                lineTo(8.51f, 3.4f)
                arcToRelative(3f, 3f, 0f, false, true, 1.07f, -0.37f)
                curveToRelative(-0.18f, 0.37f, -0.32f, 0.75f, -0.42f, 1.16f)
                arcToRelative(2f, 2f, 0f, false, false, -0.16f, 0.08f)
                lineTo(2.5f, 8f)
                lineTo(9f, 11.73f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 0f)
                lineToRelative(1.76f, -1.01f)
                curveToRelative(0.48f, 0.16f, 1f, 0.26f, 1.53f, 0.28f)
                lineToRelative(-2.8f, 1.6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.98f, 0f)
                lineTo(5f, 10.59f)
                verticalLineToRelative(3.69f)
                lineToRelative(0.17f, 0.14f)
                arcTo(8.1f, 8.1f, 0f, false, false, 10f, 16f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, 5f, -1.72f)
                close()
            }
        }.build()
        return _HatGraduationAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduationAdd20: ImageVector? = null
