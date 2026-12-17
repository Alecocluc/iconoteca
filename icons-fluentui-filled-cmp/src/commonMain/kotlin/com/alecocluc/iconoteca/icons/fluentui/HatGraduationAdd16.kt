package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduationAdd16: ImageVector
    get() {
        if (_HatGraduationAdd16 != null) {
            return _HatGraduationAdd16!!
        }
        _HatGraduationAdd16 = ImageVector.Builder(
            name = "HatGraduationAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(2.5f)
                close()
                moveToRelative(1f, 7.3f)
                curveToRelative(-0.36f, 0.1f, -0.74f, 0.16f, -1.12f, 0.19f)
                lineToRelative(-1.92f, 1.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.92f, 0f)
                lineTo(3f, 9.22f)
                verticalLineToRelative(2.27f)
                curveToRelative(0f, 0.12f, 0.04f, 0.23f, 0.12f, 0.32f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.03f, 0.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.32f, 0.32f)
                arcTo(6.57f, 6.57f, 0f, false, false, 8f, 14f)
                arcToRelative(6.57f, 6.57f, 0f, false, false, 4.53f, -1.82f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, 0.32f, -0.32f)
                lineToRelative(0.02f, -0.03f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.12f, -0.33f)
                verticalLineTo(9.8f)
                close()
                moveTo(1.23f, 5.97f)
                lineToRelative(5.09f, -3.33f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, 3.96f, 7.21f)
                lineToRelative(-0.88f, 0.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.8f, 0f)
                lineTo(2f, 7.34f)
                verticalLineToRelative(3.16f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.23f, -0.47f)
                close()
            }
        }.build()
        return _HatGraduationAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduationAdd16: ImageVector? = null
