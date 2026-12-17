package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WorkIq24: ImageVector
    get() {
        if (_WorkIq24 != null) {
            return _WorkIq24!!
        }
        _WorkIq24 = ImageVector.Builder(
            name = "WorkIq24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -3.5f, 5.77f)
                verticalLineTo(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(21f)
                arcToRelative(4f, 4f, 0f, false, true, -3.99f, -3.68f)
                curveToRelative(-0.48f, 0.12f, -0.99f, 0.18f, -1.51f, 0.18f)
                horizontalLineToRelative(-1f)
                arcToRelative(4f, 4f, 0f, true, true, 4f, -4f)
                verticalLineTo(17f)
                arcToRelative(5f, 5f, 0f, false, false, 2f, -4f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -17f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 13.5f)
                verticalLineTo(13f)
                arcTo(10f, 10f, 0f, false, true, 12f, 3f)
                close()
                moveToRelative(2.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(1f)
                arcToRelative(5f, 5f, 0f, false, false, 1.5f, -0.23f)
                verticalLineTo(15.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                close()
            }
        }.build()
        return _WorkIq24!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq24: ImageVector? = null
