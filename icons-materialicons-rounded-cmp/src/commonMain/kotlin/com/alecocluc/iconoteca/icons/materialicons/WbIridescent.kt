package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WbIridescent: ImageVector
    get() {
        if (_WbIridescent != null) {
            return _WbIridescent!!
        }
        _WbIridescent = ImageVector.Builder(
            name = "WbIridescent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 15f)
                horizontalLineToRelative(12f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3.95f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(5f, -13f)
                verticalLineToRelative(1.05f)
                curveToRelative(0f, 0.55f, 0.45f, 0.95f, 1f, 0.95f)
                reflectiveCurveToRelative(1f, -0.4f, 1f, -0.95f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                close()
                moveToRelative(7.34f, 2.3f)
                lineToRelative(-0.38f, 0.38f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(0.38f, -0.38f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                close()
                moveTo(13f, 22f)
                verticalLineToRelative(-0.96f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineTo(22f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(6.74f, -3.61f)
                lineToRelative(-0.39f, -0.39f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.38f, 0.39f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, -1.4f)
                close()
                moveTo(4.25f, 5.71f)
                lineToRelative(0.39f, 0.39f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-0.39f, -0.39f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveToRelative(-0.38f, 0.39f, -0.38f, 1.03f, 0f, 1.41f)
                close()
                moveToRelative(1.42f, 14.08f)
                lineToRelative(0.38f, -0.38f)
                arcTo(0.996f, 0.996f, 0f, true, false, 4.64f, 18f)
                lineToRelative(-0.38f, 0.38f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                close()
            }
        }.build()
        return _WbIridescent!!
    }

@Suppress("ObjectPropertyName")
private var _WbIridescent: ImageVector? = null
