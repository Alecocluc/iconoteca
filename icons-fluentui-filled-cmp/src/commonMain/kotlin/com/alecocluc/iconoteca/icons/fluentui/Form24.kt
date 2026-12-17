package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Form24: ImageVector
    get() {
        if (_Form24 != null) {
            return _Form24!!
        }
        _Form24 = ImageVector.Builder(
            name = "Form24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-0.75f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(3f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                close()
                moveTo(8.25f, 14f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveTo(12f, 10.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(0.75f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(6f, 6.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _Form24!!
    }

@Suppress("ObjectPropertyName")
private var _Form24: ImageVector? = null
