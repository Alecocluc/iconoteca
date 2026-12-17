package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CastMultiple24: ImageVector
    get() {
        if (_CastMultiple24 != null) {
            return _CastMultiple24!!
        }
        _CastMultiple24 = ImageVector.Builder(
            name = "CastMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 6.25f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5f)
                curveToRelative(-1.68f, 0.14f, -3f, 1.54f, -3f, 3.25f)
                verticalLineToRelative(4.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.24f, -3f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(3.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.5f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(8.25f)
                close()
                moveToRelative(2.25f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-0.25f, -5f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, -3f)
                curveToRelative(4f, 0f, 7.25f, 3.25f, 7.25f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.75f, -5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _CastMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _CastMultiple24: ImageVector? = null
