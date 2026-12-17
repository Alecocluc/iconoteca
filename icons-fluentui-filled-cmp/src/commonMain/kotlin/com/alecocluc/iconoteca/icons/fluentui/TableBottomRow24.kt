package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableBottomRow24: ImageVector
    get() {
        if (_TableBottomRow24 != null) {
            return _TableBottomRow24!!
        }
        _TableBottomRow24 = ImageVector.Builder(
            name = "TableBottomRow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(8.25f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.25f)
                horizontalLineTo(21f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 20.49f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.64f, 0f, -1.24f, -0.19f, -1.75f, -0.51f)
                close()
                moveToRelative(16.41f, -1.99f)
                curveToRelative(0.06f, -0.24f, 0.09f, -0.5f, 0.09f, -0.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(3.23f, 3.23f, 0f, false, false, 3.16f, -2.5f)
                close()
                moveTo(14.5f, 21f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _TableBottomRow24!!
    }

@Suppress("ObjectPropertyName")
private var _TableBottomRow24: ImageVector? = null
