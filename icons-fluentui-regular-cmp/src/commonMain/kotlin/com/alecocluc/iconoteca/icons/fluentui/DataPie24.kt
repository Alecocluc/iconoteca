package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataPie24: ImageVector
    get() {
        if (_DataPie24 != null) {
            return _DataPie24!!
        }
        _DataPie24 = ImageVector.Builder(
            name = "DataPie24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.73f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.54f, -0.22f)
                arcTo(9f, 9f, 0f, false, true, 22f, 10.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.77f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.2f, 0.08f, -0.4f, 0.23f, -0.53f)
                close()
                moveTo(14f, 3.57f)
                verticalLineTo(10f)
                horizontalLineToRelative(6.43f)
                arcTo(7.5f, 7.5f, 0f, false, false, 14f, 3.57f)
                close()
                moveToRelative(-3f, 1.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.82f, -0.75f)
                arcToRelative(9f, 9f, 0f, true, false, 9.78f, 9.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.82f)
                horizontalLineToRelative(-5.96f)
                curveTo(12.01f, 13f, 11f, 12f, 11f, 10.75f)
                verticalLineTo(4.76f)
                close()
                moveToRelative(-7.5f, 8.21f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 6f, -7.35f)
                verticalLineToRelative(5.12f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(5.1f)
                arcTo(7.5f, 7.5f, 0f, false, true, 3.5f, 12.98f)
                close()
            }
        }.build()
        return _DataPie24!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie24: ImageVector? = null
