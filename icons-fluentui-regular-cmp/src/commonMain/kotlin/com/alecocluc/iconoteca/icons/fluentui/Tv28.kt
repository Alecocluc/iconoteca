package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tv28: ImageVector
    get() {
        if (_Tv28 != null) {
            return _Tv28!!
        }
        _Tv28 = ImageVector.Builder(
            name = "Tv28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(10.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(17.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineTo(7.25f)
                curveTo(26f, 5.45f, 24.55f, 4f, 22.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(3.5f, 7.25f)
                curveToRelative(0f, -0.97f, 0.79f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.96f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(7.25f)
                close()
                moveTo(6.75f, 23f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
            }
        }.build()
        return _Tv28!!
    }

@Suppress("ObjectPropertyName")
private var _Tv28: ImageVector? = null
