package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShiftsProhibited24: ImageVector
    get() {
        if (_ShiftsProhibited24 != null) {
            return _ShiftsProhibited24!!
        }
        _ShiftsProhibited24 = ImageVector.Builder(
            name = "ShiftsProhibited24",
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
                verticalLineToRelative(5.77f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 8f, 0.8f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, -0.07f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                lineToRelative(-0.14f, -0.01f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 0.37f, 7.51f)
                horizontalLineToRelative(5.77f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(12f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                curveToRelative(0f, 0.83f, 0.25f, 1.6f, 0.7f, 2.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, false, -6.25f, 3.3f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 3.3f, -6.25f)
                lineToRelative(-5.55f, 5.56f)
                curveToRelative(0.64f, 0.44f, 1.42f, 0.69f, 2.25f, 0.69f)
                close()
            }
        }.build()
        return _ShiftsProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsProhibited24: ImageVector? = null
