package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentFolder24: ImageVector
    get() {
        if (_DocumentFolder24 != null) {
            return _DocumentFolder24!!
        }
        _DocumentFolder24 = ImageVector.Builder(
            name = "DocumentFolder24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 4.63f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-9f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineToRelative(4.13f)
                curveToRelative(-0.6f, 0.4f, -1f, 1.09f, -1f, 1.87f)
                verticalLineToRelative(8.5f)
                curveTo(3f, 20.55f, 4.46f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.78f, -0.4f, -1.47f, -1f, -1.87f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.98f, -0.63f, -1.81f, -1.5f, -2.12f)
                close()
                moveTo(5.5f, 8f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(-0.1f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.09f, -0.55f, -0.24f)
                lineToRelative(-5.6f, -6.04f)
                arcTo(2.25f, 2.25f, 0f, false, false, 8.1f, 8f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(-1f, 2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(8.1f)
                curveToRelative(0.2f, 0f, 0.4f, 0.09f, 0.55f, 0.24f)
                lineToRelative(5.6f, 6.04f)
                curveToRelative(0.43f, 0.46f, 1.03f, 0.72f, 1.65f, 0.72f)
                horizontalLineToRelative(2.85f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _DocumentFolder24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder24: ImageVector? = null
