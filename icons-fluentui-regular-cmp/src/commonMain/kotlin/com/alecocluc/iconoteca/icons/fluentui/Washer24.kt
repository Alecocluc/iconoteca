package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Washer24: ImageVector
    get() {
        if (_Washer24 != null) {
            return _Washer24!!
        }
        _Washer24 = ImageVector.Builder(
            name = "Washer24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                arcToRelative(5.25f, 5.25f, 0f, true, false, 0f, 10.5f)
                arcTo(5.25f, 5.25f, 0f, false, false, 12f, 8f)
                close()
                moveToRelative(-3.75f, 5.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 7.5f, -0.19f)
                curveToRelative(-0.18f, 0.17f, -0.39f, 0.34f, -0.7f, 0.47f)
                curveToRelative(-0.53f, 0.23f, -1.4f, 0.37f, -2.93f, -0.02f)
                curveToRelative(-1.7f, -0.42f, -2.84f, -0.17f, -3.64f, 0.33f)
                lineToRelative(-0.17f, 0.1f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, -0.06f, -0.69f)
                close()
                moveToRelative(0.75f, -7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(3.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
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
                moveTo(4.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(6.25f)
                close()
            }
        }.build()
        return _Washer24!!
    }

@Suppress("ObjectPropertyName")
private var _Washer24: ImageVector? = null
