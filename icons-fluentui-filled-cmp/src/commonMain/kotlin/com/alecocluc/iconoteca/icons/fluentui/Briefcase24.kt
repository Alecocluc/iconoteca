package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Briefcase24: ImageVector
    get() {
        if (_Briefcase24 != null) {
            return _Briefcase24!!
        }
        _Briefcase24 = ImageVector.Builder(
            name = "Briefcase24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 17.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-5.04f)
                curveToRelative(0.85f, 0.8f, 2f, 1.29f, 3.25f, 1.29f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                horizontalLineToRelative(4.75f)
                curveToRelative(1.26f, 0f, 2.4f, -0.5f, 3.25f, -1.29f)
                verticalLineToRelative(5.04f)
                close()
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.92f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.17f, 6.5f)
                horizontalLineTo(14f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -6.5f)
                horizontalLineTo(8f)
                verticalLineTo(4.25f)
                curveTo(8f, 3.01f, 9f, 2f, 10.25f, 2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-3.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Briefcase24!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase24: ImageVector? = null
