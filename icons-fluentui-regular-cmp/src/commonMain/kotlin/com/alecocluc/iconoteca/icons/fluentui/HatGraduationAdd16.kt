package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduationAdd16: ImageVector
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
                moveToRelative(0f, 9f)
                verticalLineTo(9.98f)
                curveToRelative(0.34f, -0.03f, 0.68f, -0.1f, 1f, -0.19f)
                verticalLineToRelative(1.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, 0.32f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.03f, 0.03f)
                arcToRelative(3.58f, 3.58f, 0f, false, true, -0.32f, 0.32f)
                arcTo(6.58f, 6.58f, 0f, false, true, 8f, 14.2f)
                arcToRelative(6.57f, 6.57f, 0f, false, true, -4.53f, -1.82f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -0.32f, -0.32f)
                lineToRelative(-0.02f, -0.03f)
                horizontalLineToRelative(-0.01f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 11.7f)
                verticalLineTo(8.02f)
                lineToRelative(-1f, -0.68f)
                verticalLineToRelative(3.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.23f, -0.47f)
                lineToRelative(5.09f, -3.33f)
                curveToRelative(-0.16f, 0.44f, -0.26f, 0.9f, -0.3f, 1.4f)
                lineTo(2.4f, 6.4f)
                lineToRelative(4.76f, 3.22f)
                curveToRelative(0.5f, 0.34f, 1.17f, 0.34f, 1.68f, 0f)
                lineToRelative(0.26f, -0.18f)
                curveToRelative(0.37f, 0.18f, 0.76f, 0.32f, 1.18f, 0.41f)
                lineToRelative(-0.88f, 0.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.8f, 0f)
                lineTo(4f, 8.7f)
                verticalLineToRelative(2.8f)
                arcToRelative(4.76f, 4.76f, 0f, false, false, 0.97f, 0.78f)
                curveToRelative(0.72f, 0.46f, 1.75f, 0.92f, 3.03f, 0.92f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 4f, -1.7f)
                close()
            }
        }.build()
        return _HatGraduationAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduationAdd16: ImageVector? = null
