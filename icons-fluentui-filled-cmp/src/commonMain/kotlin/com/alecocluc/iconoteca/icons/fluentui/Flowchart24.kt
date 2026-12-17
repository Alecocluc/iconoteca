package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flowchart24: ImageVector
    get() {
        if (_Flowchart24 != null) {
            return _Flowchart24!!
        }
        _Flowchart24 = ImageVector.Builder(
            name = "Flowchart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.25f)
                curveTo(3f, 4f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(2.5f)
                curveTo(9f, 3f, 10f, 4f, 10f, 5.25f)
                verticalLineToRelative(2.5f)
                curveTo(10f, 9f, 9f, 10f, 7.75f, 10f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(3.71f)
                curveToRelative(0.05f, 0.03f, 0.1f, 0.07f, 0.13f, 0.12f)
                lineToRelative(2.8f, 2.79f)
                lineToRelative(0.11f, 0.13f)
                horizontalLineTo(14f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -1.24f, 1.01f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(2.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(2.5f)
                curveTo(21f, 20f, 20f, 21f, 18.75f, 21f)
                horizontalLineToRelative(-2.5f)
                curveTo(15.01f, 21f, 14f, 20f, 14f, 18.75f)
                verticalLineToRelative(-0.5f)
                horizontalLineTo(10.3f)
                curveToRelative(-0.03f, 0.05f, -0.07f, 0.1f, -0.12f, 0.13f)
                lineToRelative(-2.79f, 2.8f)
                curveToRelative(-0.48f, 0.48f, -1.28f, 0.48f, -1.76f, 0f)
                lineToRelative(-2.8f, -2.8f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(2.8f, -2.8f)
                lineToRelative(0.13f, -0.11f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.5f)
                curveTo(4f, 10f, 3f, 9f, 3f, 7.74f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _Flowchart24!!
    }

@Suppress("ObjectPropertyName")
private var _Flowchart24: ImageVector? = null
