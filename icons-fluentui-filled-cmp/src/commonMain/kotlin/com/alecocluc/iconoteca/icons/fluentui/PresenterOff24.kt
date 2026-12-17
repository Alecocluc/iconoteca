package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenterOff24: ImageVector
    get() {
        if (_PresenterOff24 != null) {
            return _PresenterOff24!!
        }
        _PresenterOff24 = ImageVector.Builder(
            name = "PresenterOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(5.85f, 5.86f)
                curveTo(7.44f, 9.4f, 7f, 10.02f, 7f, 10.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.94f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(-8.2f)
                curveToRelative(-0.7f, 0f, -1.01f, 0.89f, -0.46f, 1.33f)
                lineTo(8f, 18.11f)
                verticalLineToRelative(1.64f)
                curveTo(8f, 21f, 9f, 22f, 10.25f, 22f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-1.64f)
                lineToRelative(0.58f, -0.47f)
                lineToRelative(4.14f, 4.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(16.18f, 13f)
                lineToRelative(2.76f, 2.76f)
                lineToRelative(1.77f, -1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.47f, -1.33f)
                horizontalLineToRelative(-4.06f)
                close()
                moveToRelative(-4f, -4f)
                lineToRelative(3f, 3f)
                horizontalLineTo(17f)
                verticalLineTo(10.61f)
                curveTo(16.92f, 9.7f, 16.16f, 9f, 15.24f, 9f)
                horizontalLineToRelative(-3.06f)
                close()
                moveTo(12f, 8f)
                arcToRelative(3f, 3f, 0f, false, true, -0.98f, -0.16f)
                lineTo(9.16f, 5.98f)
                arcTo(3f, 3f, 0f, true, true, 12f, 8f)
                close()
            }
        }.build()
        return _PresenterOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenterOff24: ImageVector? = null
