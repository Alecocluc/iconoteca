package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppGeneric24: ImageVector
    get() {
        if (_AppGeneric24 != null) {
            return _AppGeneric24!!
        }
        _AppGeneric24 = ImageVector.Builder(
            name = "AppGeneric24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 8f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(9.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8f)
                close()
                moveTo(6f, 10.35f)
                curveToRelative(0f, -0.47f, 0.38f, -0.85f, 0.85f, -0.85f)
                horizontalLineToRelative(3.3f)
                curveToRelative(0.47f, 0f, 0.85f, 0.38f, 0.85f, 0.85f)
                verticalLineToRelative(6.8f)
                curveToRelative(0f, 0.47f, -0.38f, 0.85f, -0.85f, 0.85f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -0.85f, -0.85f)
                verticalLineToRelative(-6.8f)
                close()
                moveToRelative(1.5f, 0.65f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(5.25f, -1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(12f, 13.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _AppGeneric24!!
    }

@Suppress("ObjectPropertyName")
private var _AppGeneric24: ImageVector? = null
