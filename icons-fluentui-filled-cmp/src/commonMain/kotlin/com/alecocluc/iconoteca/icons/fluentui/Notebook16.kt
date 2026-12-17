package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Notebook16: ImageVector
    get() {
        if (_Notebook16 != null) {
            return _Notebook16!!
        }
        _Notebook16 = ImageVector.Builder(
            name = "Notebook16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 1f)
                curveTo(2.78f, 1f, 2f, 1.78f, 2f, 2.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(2.75f)
                curveTo(13f, 1.78f, 12.22f, 1f, 11.25f, 1f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(4f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-5.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4f, 4.25f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(14f, 4f)
                horizontalLineToRelative(0.63f)
                curveToRelative(0.2f, 0f, 0.37f, 0.17f, 0.37f, 0.38f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.2f, -0.17f, 0.37f, -0.38f, 0.37f)
                horizontalLineTo(14f)
                verticalLineTo(4f)
                close()
                moveToRelative(0.63f, 3f)
                horizontalLineTo(14f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.63f)
                curveToRelative(0.2f, 0f, 0.37f, -0.17f, 0.37f, -0.38f)
                verticalLineTo(7.38f)
                curveToRelative(0f, -0.21f, -0.17f, -0.38f, -0.38f, -0.38f)
                close()
                moveTo(14f, 10f)
                horizontalLineToRelative(0.63f)
                curveToRelative(0.2f, 0f, 0.37f, 0.17f, 0.37f, 0.38f)
                verticalLineToRelative(1.24f)
                curveToRelative(0f, 0.21f, -0.17f, 0.38f, -0.38f, 0.38f)
                horizontalLineTo(14f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Notebook16!!
    }

@Suppress("ObjectPropertyName")
private var _Notebook16: ImageVector? = null
