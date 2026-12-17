package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableInsertRow24: ImageVector
    get() {
        if (_TableInsertRow24 != null) {
            return _TableInsertRow24!!
        }
        _TableInsertRow24 = ImageVector.Builder(
            name = "TableInsertRow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 4.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(8f, 8f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 8f, 3f, 8.9f, 3f, 10f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 1f, 2f, 2.25f, 2f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                close()
                moveToRelative(1.5f, 8f)
                horizontalLineToRelative(5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(9.25f, 0f)
                horizontalLineTo(16f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, 0.9f, 2.25f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, -1f, 2f, -2.25f, 2f)
                close()
                moveToRelative(-15f, 5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _TableInsertRow24!!
    }

@Suppress("ObjectPropertyName")
private var _TableInsertRow24: ImageVector? = null
