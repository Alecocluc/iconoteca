package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Goland: ImageVector
    get() {
        if (_Goland != null) {
            return _Goland!!
        }
        _Goland = ImageVector.Builder(
            name = "Goland",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(6.764f, 3f)
                arcToRelative(5.448f, 5.448f, 0f, false, true, 3.892f, 1.356f)
                lineTo(9.284f, 6.012f)
                arcTo(3.652f, 3.652f, 0f, false, false, 6.696f, 5f)
                curveToRelative(-1.6f, 0f, -2.844f, 1.4f, -2.844f, 3.08f)
                verticalLineToRelative(0.028f)
                curveToRelative(0f, 1.812f, 1.244f, 3.14f, 3f, 3.14f)
                arcToRelative(3.468f, 3.468f, 0f, false, false, 2.048f, -0.596f)
                verticalLineTo(9.228f)
                horizontalLineTo(6.708f)
                verticalLineToRelative(-1.88f)
                horizontalLineTo(11f)
                verticalLineToRelative(4.296f)
                arcToRelative(6.428f, 6.428f, 0f, false, true, -4.228f, 1.572f)
                curveToRelative(-3.076f, 0f, -5.196f, -2.164f, -5.196f, -5.092f)
                verticalLineToRelative(-0.028f)
                arcTo(5.08f, 5.08f, 0f, false, true, 6.764f, 3f)
                close()
                moveToRelative(10.432f, 0f)
                curveToRelative(3.052f, 0f, 5.244f, 2.276f, 5.244f, 5.088f)
                verticalLineToRelative(0.028f)
                arcToRelative(5.116f, 5.116f, 0f, false, true, -5.272f, 5.12f)
                curveToRelative(-3.056f, -0.02f, -5.248f, -2.296f, -5.248f, -5.112f)
                verticalLineToRelative(-0.028f)
                arcTo(5.116f, 5.116f, 0f, false, true, 17.196f, 3f)
                close()
                moveToRelative(-0.028f, 2f)
                arcTo(2.96f, 2.96f, 0f, false, false, 14.2f, 8.068f)
                verticalLineToRelative(0.028f)
                arcToRelative(3.008f, 3.008f, 0f, false, false, 3f, 3.112f)
                arcToRelative(2.96f, 2.96f, 0f, false, false, 2.964f, -3.084f)
                verticalLineToRelative(-0.028f)
                arcTo(3.004f, 3.004f, 0f, false, false, 17.168f, 5f)
                close()
                moveTo(2.252f, 19.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(21f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Goland!!
    }

@Suppress("ObjectPropertyName")
private var _Goland: ImageVector? = null
