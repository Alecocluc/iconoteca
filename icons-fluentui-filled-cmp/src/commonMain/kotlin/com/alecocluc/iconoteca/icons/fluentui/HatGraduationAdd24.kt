package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduationAdd24: ImageVector
    get() {
        if (_HatGraduationAdd24 != null) {
            return _HatGraduationAdd24!!
        }
        _HatGraduationAdd24 = ImageVector.Builder(
            name = "HatGraduationAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(18f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-0.5f, 6f)
                horizontalLineToRelative(0.27f)
                lineToRelative(-3.65f, 2.38f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, -4.24f, 0f)
                lineTo(3f, 10.88f)
                verticalLineToRelative(5.37f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.09f, 0.02f, -0.17f, 0.04f, -0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.3f, -0.88f)
                lineTo(9.92f, 3.7f)
                curveToRelative(0.63f, -0.4f, 1.34f, -0.6f, 2.06f, -0.61f)
                arcTo(6.5f, 6.5f, 0f, false, false, 17.5f, 13f)
                close()
                moveTo(5f, 17.75f)
                verticalLineToRelative(-3.77f)
                lineToRelative(4.06f, 2.66f)
                arcToRelative(5.37f, 5.37f, 0f, false, false, 5.88f, 0f)
                lineTo(19f, 13.98f)
                verticalLineToRelative(3.77f)
                curveToRelative(0f, 0.16f, -0.05f, 0.32f, -0.15f, 0.45f)
                lineToRelative(-0.01f, 0.02f)
                lineToRelative(-0.02f, 0.01f)
                verticalLineToRelative(0.02f)
                arcToRelative(3.4f, 3.4f, 0f, false, true, -0.41f, 0.43f)
                curveToRelative(-0.28f, 0.27f, -0.7f, 0.61f, -1.25f, 0.96f)
                arcTo(9.7f, 9.7f, 0f, false, true, 12f, 21f)
                arcToRelative(9.7f, 9.7f, 0f, false, true, -5.16f, -1.36f)
                arcToRelative(7.43f, 7.43f, 0f, false, true, -1.68f, -1.42f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.16f, -0.46f)
                close()
            }
        }.build()
        return _HatGraduationAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduationAdd24: ImageVector? = null
