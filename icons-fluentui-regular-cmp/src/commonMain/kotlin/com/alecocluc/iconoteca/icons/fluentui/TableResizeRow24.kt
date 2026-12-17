package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableResizeRow24: ImageVector
    get() {
        if (_TableResizeRow24 != null) {
            return _TableResizeRow24!!
        }
        _TableResizeRow24 = ImageVector.Builder(
            name = "TableResizeRow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 15.58f)
                verticalLineTo(8.42f)
                lineToRelative(1f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -1.13f)
                lineToRelative(-2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 0f)
                lineToRelative(-2.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1f, 1.12f)
                lineToRelative(1f, -0.89f)
                verticalLineToRelative(7.16f)
                lineToRelative(-1f, -0.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1f, 1.12f)
                lineToRelative(2.25f, 2f)
                lineToRelative(0.01f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -0.01f)
                lineToRelative(2.24f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -1.12f)
                lineToRelative(-1f, 0.89f)
                close()
                moveToRelative(5f, 5.42f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(1.75f, -3.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(5.15f)
                lineToRelative(-1.06f, -0.94f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.42f, -0.56f)
                horizontalLineTo(4.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.67f)
                curveToRelative(0.1f, -0.2f, 0.24f, -0.4f, 0.42f, -0.56f)
                lineToRelative(1.06f, -0.94f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(-5.15f)
                lineToRelative(1.06f, 0.94f)
                curveToRelative(0.18f, 0.16f, 0.32f, 0.35f, 0.42f, 0.56f)
                horizontalLineToRelative(3.67f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-3.67f)
                curveToRelative(-0.1f, 0.2f, -0.24f, 0.4f, -0.42f, 0.56f)
                lineToRelative(-1.06f, 0.94f)
                horizontalLineToRelative(5.15f)
                verticalLineToRelative(0.25f)
                close()
            }
        }.build()
        return _TableResizeRow24!!
    }

@Suppress("ObjectPropertyName")
private var _TableResizeRow24: ImageVector? = null
