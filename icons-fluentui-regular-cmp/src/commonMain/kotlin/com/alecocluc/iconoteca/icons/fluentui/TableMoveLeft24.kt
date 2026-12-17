package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMoveLeft24: ImageVector
    get() {
        if (_TableMoveLeft24 != null) {
            return _TableMoveLeft24!!
        }
        _TableMoveLeft24 = ImageVector.Builder(
            name = "TableMoveLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-4.27f)
                arcTo(1.75f, 1.75f, 0f, false, false, 10.48f, 14f)
                horizontalLineTo(14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-3.52f)
                arcTo(1.75f, 1.75f, 0f, false, false, 8.5f, 8.02f)
                verticalLineTo(3.75f)
                close()
                moveTo(10f, 19.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5.5f, -4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(4f, -5.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(0f, -1.5f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-9.5f, -4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-0.75f, 4.69f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.75f, 0.06f, 1.06f)
                lineToRelative(-0.89f, 1f)
                horizontalLineToRelative(2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.42f)
                lineToRelative(0.9f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 1f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1f)
                lineToRelative(2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.06f)
                close()
            }
        }.build()
        return _TableMoveLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveLeft24: ImageVector? = null
