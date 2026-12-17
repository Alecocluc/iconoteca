package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dataiku: ImageVector
    get() {
        if (_Dataiku != null) {
            return _Dataiku!!
        }
        _Dataiku = ImageVector.Builder(
            name = "Dataiku",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(6.527f, 15.34f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(-0.934f)
                horizontalLineToRelative(6.026f)
                close()
                moveToRelative(-0.739f, -8.73f)
                reflectiveCurveToRelative(-0.412f, 0.543f, -0.193f, 1.995f)
                curveToRelative(0.41f, 2.724f, -1.02f, 5.15f, -3.56f, 5.15f)
                horizontalLineToRelative(-1.87f)
                reflectiveCurveToRelative(-1.835f, -0.092f, -2.933f, 1.01f)
                curveToRelative(-3.263f, 3.269f, -4.04f, 4.116f, -4.274f, 4.233f)
                curveToRelative(-0.15f, 0.08f, -0.188f, -0.093f, -0.188f, -0.093f)
                lineToRelative(9.644f, -11.891f)
                curveToRelative(-0.203f, -2.145f, 2.34f, -2.715f, 3.278f, -1.13f)
                lineToRelative(0.884f, -0.248f)
                close()
                moveToRelative(-1.599f, -0.614f)
                arcToRelative(0.476f, 0.476f, 0f, true, false, 0.47f, 0.474f)
                arcToRelative(0.476f, 0.476f, 0f, false, false, -0.47f, -0.474f)
                close()
            }
        }.build()
        return _Dataiku!!
    }

@Suppress("ObjectPropertyName")
private var _Dataiku: ImageVector? = null
